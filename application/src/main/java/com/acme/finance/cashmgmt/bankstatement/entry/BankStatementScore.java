package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A bank statement score as the bank statement team keeps it. */
public final class BankStatementScore {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final double cost;
    private final String source;
    private final String region;
    private final int capacity;
    private final String segment;
    private final String phone;
    private BankStatementScoreStatus status;

    public BankStatementScore(
            String code,
            String name,
            Map<String, String> attributes,
            double cost,
            String source,
            String region,
            int capacity,
            String segment,
            String phone,
            BankStatementScoreStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.cost = cost;
        this.source = source;
        this.region = region;
        this.capacity = capacity;
        this.segment = segment;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public String getRegion() {
        return region;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSegment() {
        return segment;
    }

    public String getPhone() {
        return phone;
    }

    public BankStatementScoreStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementScoreStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BankStatementScoreStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == BankStatementScoreStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "bank statement score", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveVolume() {
        return Math.round((cost + (double) capacity) * 100.0) / 100.0;
    }

    public BankStatementScore copy() {
        return new BankStatementScore(code, name, attributes, cost, source, region, capacity, segment, phone, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
