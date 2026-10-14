package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.text.Text;

/** A legacy purchase card slot. Its code is unique within a tenant. */
public final class LegacyPurchaseCardSlot {
    private String code;
    private String label;
    private String country;
    private final double margin;
    private final String segment;
    private LegacyPurchaseCardSlotStatus status;

    public LegacyPurchaseCardSlot(
            String code,
            String label,
            String country,
            double margin,
            String segment,
            LegacyPurchaseCardSlotStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.margin = margin;
        this.segment = segment;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMargin() {
        return margin;
    }

    public String getSegment() {
        return segment;
    }

    public LegacyPurchaseCardSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPurchaseCardSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyPurchaseCardSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyPurchaseCardSlotStatus.PENDING;
            }
            case PENDING -> {
                return next == LegacyPurchaseCardSlotStatus.ACTIVE || next == LegacyPurchaseCardSlotStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == LegacyPurchaseCardSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LegacyPurchaseCardSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPurchaseCardSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy purchase card slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy purchase card slot", code);
    }

    public double measuredValue() {
        return margin;
    }

    public LegacyPurchaseCardSlot copy() {
        return new LegacyPurchaseCardSlot(code, label, country, margin, segment, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
