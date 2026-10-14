package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;

/** The record of a fund proposal and its current status. */
public final class FundProposal {
    private final String code;
    private final String name;
    private final int batchSize;
    private final double taxRate;
    private final double margin;
    private final String phone;
    private final String fiscalPeriod;
    private final boolean pinned;
    private final double discount;
    private FundProposalStatus status;

    public FundProposal(
            String code,
            String name,
            int batchSize,
            double taxRate,
            double margin,
            String phone,
            String fiscalPeriod,
            boolean pinned,
            double discount,
            FundProposalStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.taxRate = taxRate;
        this.margin = margin;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.pinned = pinned;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMargin() {
        return margin;
    }

    public String getPhone() {
        return phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getDiscount() {
        return discount;
    }

    public FundProposalStatus getStatus() {
        return status;
    }

    public void setStatus(FundProposalStatus status) {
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

    public boolean canMoveTo(FundProposalStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FundProposalStatus.READY || next == FundProposalStatus.STOPPED;
            }
            case WARMING -> {
                return next == FundProposalStatus.DRAINING || next == FundProposalStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FundProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund proposal", code);
    }

    public double projectedExposure() {
        return Math.round((taxRate + discount) * 100.0) / 100.0;
    }

    public FundProposal copy() {
        return new FundProposal(code, name, batchSize, taxRate, margin, phone, fiscalPeriod, pinned, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
