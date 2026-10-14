package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;

/** One strict allocation cycle, with what the planners need to act on it. */
public final class StrictAllocationCycle {
    private String code;
    private String label;
    private final double rate;
    private String region;
    private int endsAt;
    private final String phone;
    private StrictAllocationCycleStatus status;

    public StrictAllocationCycle(
            String code,
            String label,
            double rate,
            String region,
            int endsAt,
            String phone,
            StrictAllocationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.region = region;
        this.endsAt = endsAt;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRate() {
        return rate;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public StrictAllocationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAllocationCycleStatus status) {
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

    public boolean canMoveTo(StrictAllocationCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictAllocationCycleStatus.WARMING || next == StrictAllocationCycleStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictAllocationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict allocation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round((rate + (double) endsAt) * 100.0) / 100.0;
    }

    public StrictAllocationCycle copy() {
        return new StrictAllocationCycle(code, label, rate, region, endsAt, phone, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
