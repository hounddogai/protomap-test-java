package com.acme.finance.kit.table;

import java.util.ArrayList;
import java.util.List;

public final class Tables {
    private Tables() {}

    public static Table newTable(String title, List<String> headers) {
        return new Table(title, headers, new ArrayList<>());
    }
}
