package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;

/** One standalone price audit, with what the planners need to act on it. */
public final class StandalonePriceAudit {
    private String code;
    private String title;
    private final String notes;
    private final String channel;
    private int expiresAt;
    private int version;
    private int quantity;
    private final String unit;
    private StandalonePriceAuditStatus status;

    public StandalonePriceAudit(
            String code,
            String title,
            String notes,
            String channel,
            int expiresAt,
            int version,
            int quantity,
            String unit,
            StandalonePriceAuditStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.channel = channel;
        this.expiresAt = expiresAt;
        this.version = version;
        this.quantity = quantity;
        this.unit = unit;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNotes() {
        return notes;
    }

    public String getChannel() {
        return channel;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public StandalonePriceAuditStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceAuditStatus status) {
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

    public boolean canMoveTo(StandalonePriceAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceAuditStatus.GRANTED || next == StandalonePriceAuditStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == StandalonePriceAuditStatus.REVOKED;
            }
            case REVOKED -> {
                return next == StandalonePriceAuditStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) expiresAt - (double) quantity) * 100.0) / 100.0;
    }

    public StandalonePriceAudit copy() {
        return new StandalonePriceAudit(code, title, notes, channel, expiresAt, version, quantity, unit, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
