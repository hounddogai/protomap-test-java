package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional capital call cycle as the capital call team keeps it. */
public final class RegionalCapitalCallCycle {
    private final String code;
    private final String name;
    private final boolean approved;
    private int createdAt;
    private final String reviewer;
    private final Map<String, String> attributes;
    private RegionalCapitalCallCycleStatus status;

    public RegionalCapitalCallCycle(
            String code,
            String name,
            boolean approved,
            int createdAt,
            String reviewer,
            Map<String, String> attributes,
            RegionalCapitalCallCycleStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RegionalCapitalCallCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCapitalCallCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCapitalCallCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RegionalCapitalCallCycleStatus.IN_PROGRESS || next == RegionalCapitalCallCycleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RegionalCapitalCallCycleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCapitalCallCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional capital call cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double measuredValue() {
        return (double) createdAt;
    }

    public RegionalCapitalCallCycle copy() {
        return new RegionalCapitalCallCycle(code, name, approved, createdAt, reviewer, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
