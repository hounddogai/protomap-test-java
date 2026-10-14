package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;

/** The record of a fallback plan version allocation and its current status. */
public final class FallbackPlanVersionAllocation {
    private final String code;
    private final String label;
    private final String summary;
    private final double interestRate;
    private int version;
    private FallbackPlanVersionAllocationStatus status;

    public FallbackPlanVersionAllocation(
            String code,
            String label,
            String summary,
            double interestRate,
            int version,
            FallbackPlanVersionAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.interestRate = interestRate;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public FallbackPlanVersionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPlanVersionAllocationStatus status) {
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

    public boolean canMoveTo(FallbackPlanVersionAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackPlanVersionAllocationStatus.APPROVED || next == FallbackPlanVersionAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == FallbackPlanVersionAllocationStatus.REJECTED || next == FallbackPlanVersionAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FallbackPlanVersionAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackPlanVersionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback plan version allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) version + interestRate) * 100.0) / 100.0;
    }

    public FallbackPlanVersionAllocation copy() {
        return new FallbackPlanVersionAllocation(code, label, summary, interestRate, version, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
