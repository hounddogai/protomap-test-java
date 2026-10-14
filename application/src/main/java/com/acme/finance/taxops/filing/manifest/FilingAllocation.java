package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;

/** A filing allocation as the filing team keeps it. */
public final class FilingAllocation {
    private String code;
    private final String title;
    private double taxRate;
    private final int sequence;
    private final double principal;
    private final double interestRate;
    private final double threshold;
    private int endsAt;
    private final double approvalLimit;
    private FilingAllocationStatus status;

    public FilingAllocation(
            String code,
            String title,
            double taxRate,
            int sequence,
            double principal,
            double interestRate,
            double threshold,
            int endsAt,
            double approvalLimit,
            FilingAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.sequence = sequence;
        this.principal = principal;
        this.interestRate = interestRate;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public FilingAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAllocationStatus status) {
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

    public boolean canMoveTo(FilingAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingAllocationStatus.RUNNING || next == FilingAllocationStatus.FAILED;
            }
            case QUEUED -> {
                return next == FilingAllocationStatus.FAILED;
            }
            case RUNNING -> {
                return next == FilingAllocationStatus.DONE || next == FilingAllocationStatus.FAILED;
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

    public void moveTo(FilingAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round((taxRate - threshold) * 100.0) / 100.0;
    }

    public FilingAllocation copy() {
        return new FilingAllocation(
                code,
                title,
                taxRate,
                sequence,
                principal,
                interestRate,
                threshold,
                endsAt,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
