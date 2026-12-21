package com.example.demo;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;

import org.junit.Test;

import com.example.demo.FailingTestWithCollectionsTest.TestCollectionSourceProvider;

public class VarCollectionTest {
    @Test
    public void inferArrayListFromCollectionResult() {
        var provider = mock(TestCollectionSourceProvider.class);
        var result = provider.getCollection(new ArrayList<Integer>());
        given(result).willReturn(new ArrayList<>());
    }
}
