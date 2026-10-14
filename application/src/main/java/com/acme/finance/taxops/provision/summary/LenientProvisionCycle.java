package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;

/** One lenient provision cycle, with what the planners need to act on it. */
public final class LenientProvisionCycle {
    private String code;
    private String name;
    private double ceiling;
    private final int graceDays;
    private int tenorDays;
    private LenientProvisionCycleStatus status;

    public LenientProvisionCycle(
            String code,
            String name,
            double ceiling,
            int graceDays,
            int tenorDays,
            LenientProvisionCycleStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.tenorDays = tenorDays;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public LenientProvisionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientProvisionCycleStatus status) {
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

    public boolean canMoveTo(LenientProvisionCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientProvisionCycleStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == LenientProvisionCycleStatus.DRAINING;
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

    public void moveTo(LenientProvisionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient provision cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient provision cycle", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) graceDays + ceiling) * 100.0) / 100.0;
    }

    public LenientProvisionCycle copy() {
        return new LenientProvisionCycle(code, name, ceiling, graceDays, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
