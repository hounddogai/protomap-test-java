package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;

/** The record of a tiered consolidation proposal and its current status. */
public final class TieredConsolidationProposal {
    private String code;
    private String name;
    private final String checksum;
    private final String notes;
    private final String ownerId;
    private final String invoiceRef;
    private final String locale;
    private final double approvalLimit;
    private double rate;
    private final double threshold;
    private TieredConsolidationProposalStatus status;

    public TieredConsolidationProposal(
            String code,
            String name,
            String checksum,
            String notes,
            String ownerId,
            String invoiceRef,
            String locale,
            double approvalLimit,
            double rate,
            double threshold,
            TieredConsolidationProposalStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.notes = notes;
        this.ownerId = ownerId;
        this.invoiceRef = invoiceRef;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
        this.threshold = threshold;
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

    public String getChecksum() {
        return checksum;
    }

    public String getNotes() {
        return notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLocale() {
        return locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getThreshold() {
        return threshold;
    }

    public TieredConsolidationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(TieredConsolidationProposalStatus status) {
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

    public boolean canMoveTo(TieredConsolidationProposalStatus next) {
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
                return next == TieredConsolidationProposalStatus.REJECTED;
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

    public void moveTo(TieredConsolidationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered consolidation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((rate - threshold) * 100.0) / 100.0;
    }

    public TieredConsolidationProposal copy() {
        return new TieredConsolidationProposal(
                code,
                name,
                checksum,
                notes,
                ownerId,
                invoiceRef,
                locale,
                approvalLimit,
                rate,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
