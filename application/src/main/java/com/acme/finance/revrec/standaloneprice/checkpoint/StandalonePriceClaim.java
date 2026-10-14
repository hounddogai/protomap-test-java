package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.text.Text;

/** A standalone price claim. Its code is unique within a tenant. */
public final class StandalonePriceClaim {
    private final String code;
    private final String label;
    private final String segment;
    private final String ledgerCode;
    private final double amount;
    private final double weight;
    private final boolean pinned;
    private int revision;
    private final boolean approved;
    private final String fiscalPeriod;
    private final double exposure;
    private StandalonePriceClaimStatus status;

    public StandalonePriceClaim(
            String code,
            String label,
            String segment,
            String ledgerCode,
            double amount,
            double weight,
            boolean pinned,
            int revision,
            boolean approved,
            String fiscalPeriod,
            double exposure,
            StandalonePriceClaimStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.ledgerCode = ledgerCode;
        this.amount = amount;
        this.weight = weight;
        this.pinned = pinned;
        this.revision = revision;
        this.approved = approved;
        this.fiscalPeriod = fiscalPeriod;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getExposure() {
        return exposure;
    }

    public StandalonePriceClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceClaimStatus.GRANTED || next == StandalonePriceClaimStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StandalonePriceClaimStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price claim", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) revision - weight) * 100.0) / 100.0;
    }

    public StandalonePriceClaim copy() {
        return new StandalonePriceClaim(
                code,
                label,
                segment,
                ledgerCode,
                amount,
                weight,
                pinned,
                revision,
                approved,
                fiscalPeriod,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
