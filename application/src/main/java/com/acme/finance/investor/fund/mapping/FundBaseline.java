package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;

/** One fund baseline, with what the planners need to act on it. */
public final class FundBaseline {
    private String code;
    private final String name;
    private final int bookingDate;
    private final String summary;
    private final double approvalLimit;
    private double amount;
    private final String source;
    private final boolean approved;
    private final String costCenter;
    private final double ceiling;
    private final boolean archived;
    private FundBaselineStatus status;

    public FundBaseline(
            String code,
            String name,
            int bookingDate,
            String summary,
            double approvalLimit,
            double amount,
            String source,
            boolean approved,
            String costCenter,
            double ceiling,
            boolean archived,
            FundBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.summary = summary;
        this.approvalLimit = approvalLimit;
        this.amount = amount;
        this.source = source;
        this.approved = approved;
        this.costCenter = costCenter;
        this.ceiling = ceiling;
        this.archived = archived;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSummary() {
        return summary;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSource() {
        return source;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isArchived() {
        return archived;
    }

    public FundBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(FundBaselineStatus status) {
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

    public boolean canMoveTo(FundBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FundBaselineStatus.READY || next == FundBaselineStatus.STOPPED;
            }
            case READY -> {
                return next == FundBaselineStatus.DRAINING || next == FundBaselineStatus.STOPPED;
            }
            case DRAINING -> {
                return next == FundBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netTotal() {
        return Math.round((amount - ceiling) * 100.0) / 100.0;
    }

    public FundBaseline copy() {
        return new FundBaseline(
                code,
                name,
                bookingDate,
                summary,
                approvalLimit,
                amount,
                source,
                approved,
                costCenter,
                ceiling,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
