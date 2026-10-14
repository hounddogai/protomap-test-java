package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.text.Text;

/** A rolling covenant cycle as the covenant team keeps it. */
public final class RollingCovenantCycle {
    private String code;
    private String name;
    private final String costCenter;
    private String region;
    private final String label;
    private final int durationMinutes;
    private RollingCovenantCycleStatus status;

    public RollingCovenantCycle(
            String code,
            String name,
            String costCenter,
            String region,
            String label,
            int durationMinutes,
            RollingCovenantCycleStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.region = region;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public RollingCovenantCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCovenantCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingCovenantCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RollingCovenantCycleStatus.REJECTED || next == RollingCovenantCycleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RollingCovenantCycleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingCovenantCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling covenant cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public RollingCovenantCycle copy() {
        return new RollingCovenantCycle(code, name, costCenter, region, label, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
