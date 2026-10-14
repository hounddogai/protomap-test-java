package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;

/** A driver allocation as the driver team keeps it. */
public final class DriverAllocation {
    private String code;
    private String name;
    private final double exposure;
    private String counterparty;
    private final double minimum;
    private final double approvalLimit;
    private DriverAllocationStatus status;

    public DriverAllocation(
            String code,
            String name,
            double exposure,
            String counterparty,
            double minimum,
            double approvalLimit,
            DriverAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.counterparty = counterparty;
        this.minimum = minimum;
        this.approvalLimit = approvalLimit;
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

    public double getExposure() {
        return exposure;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public DriverAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(DriverAllocationStatus status) {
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

    public boolean canMoveTo(DriverAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DriverAllocationStatus.DRAINING;
            }
            case WARMING -> {
                return next == DriverAllocationStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DriverAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DriverAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round(exposure * minimum * 100.0) / 100.0;
    }

    public DriverAllocation copy() {
        return new DriverAllocation(code, name, exposure, counterparty, minimum, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
