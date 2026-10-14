package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;

/** A global spend limit group. Its code is unique within a tenant. */
public final class GlobalSpendLimitGroup {
    private final String code;
    private final String label;
    private final double exposure;
    private final double minimum;
    private final int graceDays;
    private GlobalSpendLimitGroupStatus status;

    public GlobalSpendLimitGroup(
            String code,
            String label,
            double exposure,
            double minimum,
            int graceDays,
            GlobalSpendLimitGroupStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.minimum = minimum;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public GlobalSpendLimitGroupStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitGroupStatus status) {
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

    public boolean canMoveTo(GlobalSpendLimitGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalSpendLimitGroupStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalSpendLimitGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round((minimum + exposure) * 100.0) / 100.0;
    }

    public GlobalSpendLimitGroup copy() {
        return new GlobalSpendLimitGroup(code, label, exposure, minimum, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
