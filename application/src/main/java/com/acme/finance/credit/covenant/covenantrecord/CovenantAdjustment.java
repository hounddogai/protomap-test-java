package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;

/** One covenant adjustment, with what the planners need to act on it. */
public final class CovenantAdjustment {
    private final String code;
    private final String name;
    private double principal;
    private final int tenorDays;
    private final boolean approved;
    private String checksum;
    private double maximum;
    private final int valueDate;
    private CovenantAdjustmentStatus status;

    public CovenantAdjustment(
            String code,
            String name,
            double principal,
            int tenorDays,
            boolean approved,
            String checksum,
            double maximum,
            int valueDate,
            CovenantAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.tenorDays = tenorDays;
        this.approved = approved;
        this.checksum = checksum;
        this.maximum = maximum;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CovenantAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == CovenantAdjustmentStatus.QUEUED || next == CovenantAdjustmentStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round(((double) tenorDays - (double) valueDate) * 100.0) / 100.0;
    }

    public CovenantAdjustment copy() {
        return new CovenantAdjustment(code, name, principal, tenorDays, approved, checksum, maximum, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
