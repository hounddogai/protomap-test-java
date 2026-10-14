package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.text.Text;

/** The record of a pending standalone price quota and its current status. */
public final class PendingStandalonePriceQuota {
    private String code;
    private String label;
    private final String segment;
    private final boolean approved;
    private final double discount;
    private PendingStandalonePriceQuotaStatus status;

    public PendingStandalonePriceQuota(
            String code,
            String label,
            String segment,
            boolean approved,
            double discount,
            PendingStandalonePriceQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.approved = approved;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getDiscount() {
        return discount;
    }

    public PendingStandalonePriceQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PendingStandalonePriceQuotaStatus status) {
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

    public boolean canMoveTo(PendingStandalonePriceQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingStandalonePriceQuotaStatus.GRANTED || next == PendingStandalonePriceQuotaStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PendingStandalonePriceQuotaStatus.REVOKED || next == PendingStandalonePriceQuotaStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingStandalonePriceQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending standalone price quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return discount;
    }

    public PendingStandalonePriceQuota copy() {
        return new PendingStandalonePriceQuota(code, label, segment, approved, discount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
