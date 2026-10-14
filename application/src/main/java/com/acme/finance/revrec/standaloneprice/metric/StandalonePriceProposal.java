package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.text.Text;

/** A standalone price proposal as the standalone price team keeps it. */
public final class StandalonePriceProposal {
    private final String code;
    private final String name;
    private int quantity;
    private int version;
    private double approvalLimit;
    private final double amount;
    private int startsAt;
    private final double threshold;
    private final int revision;
    private StandalonePriceProposalStatus status;

    public StandalonePriceProposal(
            String code,
            String name,
            int quantity,
            int version,
            double approvalLimit,
            double amount,
            int startsAt,
            double threshold,
            int revision,
            StandalonePriceProposalStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.version = version;
        this.approvalLimit = approvalLimit;
        this.amount = amount;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getAmount() {
        return amount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRevision() {
        return revision;
    }

    public StandalonePriceProposalStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StandalonePriceProposalStatus.PUBLISHED || next == StandalonePriceProposalStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StandalonePriceProposalStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == StandalonePriceProposalStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedTotal() {
        return Math.round(approvalLimit * (double) version * 100.0) / 100.0;
    }

    public StandalonePriceProposal copy() {
        return new StandalonePriceProposal(
                code,
                name,
                quantity,
                version,
                approvalLimit,
                amount,
                startsAt,
                threshold,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
