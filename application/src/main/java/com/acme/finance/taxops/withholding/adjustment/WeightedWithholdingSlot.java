package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.text.Text;

/** A weighted withholding slot as the withholding team keeps it. */
public final class WeightedWithholdingSlot {
    private String code;
    private final String title;
    private String name;
    private final boolean archived;
    private int expiresAt;
    private final String currency;
    private WeightedWithholdingSlotStatus status;

    public WeightedWithholdingSlot(
            String code,
            String title,
            String name,
            boolean archived,
            int expiresAt,
            String currency,
            WeightedWithholdingSlotStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.archived = archived;
        this.expiresAt = expiresAt;
        this.currency = currency;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCurrency() {
        return currency;
    }

    public WeightedWithholdingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedWithholdingSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedWithholdingSlotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedWithholdingSlotStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == WeightedWithholdingSlotStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == WeightedWithholdingSlotStatus.REOPENED;
            }
            case REOPENED -> {
                return next == WeightedWithholdingSlotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedWithholdingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted withholding slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted withholding slot", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public WeightedWithholdingSlot copy() {
        return new WeightedWithholdingSlot(code, title, name, archived, expiresAt, currency, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
