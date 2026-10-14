package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;

/** A allocation preference as the allocation team keeps it. */
public final class AllocationPreference {
    private final String code;
    private final String label;
    private final double cost;
    private final String counterparty;
    private double ratio;
    private String name;
    private int version;
    private final int priority;
    private final String channel;
    private final double minimum;
    private AllocationPreferenceStatus status;

    public AllocationPreference(
            String code,
            String label,
            double cost,
            String counterparty,
            double ratio,
            String name,
            int version,
            int priority,
            String channel,
            double minimum,
            AllocationPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.counterparty = counterparty;
        this.ratio = ratio;
        this.name = name;
        this.version = version;
        this.priority = priority;
        this.channel = channel;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getPriority() {
        return priority;
    }

    public String getChannel() {
        return channel;
    }

    public double getMinimum() {
        return minimum;
    }

    public AllocationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AllocationPreferenceStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AllocationPreferenceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round((double) priority * (double) version * 100.0) / 100.0;
    }

    public AllocationPreference copy() {
        return new AllocationPreference(
                code,
                label,
                cost,
                counterparty,
                ratio,
                name,
                version,
                priority,
                channel,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
