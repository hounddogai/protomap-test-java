package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;

/** One batched standalone price claim, with what the planners need to act on it. */
public final class BatchedStandalonePriceClaim {
    private final String code;
    private final String title;
    private final String description;
    private final String counterparty;
    private final String reviewer;
    private final int graceDays;
    private BatchedStandalonePriceClaimStatus status;

    public BatchedStandalonePriceClaim(
            String code,
            String title,
            String description,
            String counterparty,
            String reviewer,
            int graceDays,
            BatchedStandalonePriceClaimStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.counterparty = counterparty;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public BatchedStandalonePriceClaimStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedStandalonePriceClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedStandalonePriceClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedStandalonePriceClaimStatus.IN_PROGRESS || next == BatchedStandalonePriceClaimStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == BatchedStandalonePriceClaimStatus.IN_PROGRESS || next == BatchedStandalonePriceClaimStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == BatchedStandalonePriceClaimStatus.COMPLETED || next == BatchedStandalonePriceClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BatchedStandalonePriceClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedStandalonePriceClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched standalone price claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched standalone price claim", code);
    }

    public double measuredValue() {
        return (double) graceDays;
    }

    public BatchedStandalonePriceClaim copy() {
        return new BatchedStandalonePriceClaim(code, title, description, counterparty, reviewer, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
