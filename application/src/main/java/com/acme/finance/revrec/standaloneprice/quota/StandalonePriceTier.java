package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.text.Text;

/** One standalone price tier, with what the planners need to act on it. */
public final class StandalonePriceTier {
    private String code;
    private String name;
    private final String country;
    private String notes;
    private final String fiscalPeriod;
    private int quantity;
    private int limit;
    private final String locale;
    private final String category;
    private final String channel;
    private StandalonePriceTierStatus status;

    public StandalonePriceTier(
            String code,
            String name,
            String country,
            String notes,
            String fiscalPeriod,
            int quantity,
            int limit,
            String locale,
            String category,
            String channel,
            StandalonePriceTierStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.notes = notes;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.limit = limit;
        this.locale = locale;
        this.category = category;
        this.channel = channel;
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

    public String getCountry() {
        return country;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getLocale() {
        return locale;
    }

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public StandalonePriceTierStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceTierStatus status) {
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

    public boolean canMoveTo(StandalonePriceTierStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StandalonePriceTierStatus.CLOSED;
            }
            case PENDING -> {
                return next == StandalonePriceTierStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == StandalonePriceTierStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == StandalonePriceTierStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) quantity - (double) limit) * 100.0) / 100.0;
    }

    public StandalonePriceTier copy() {
        return new StandalonePriceTier(
                code,
                name,
                country,
                notes,
                fiscalPeriod,
                quantity,
                limit,
                locale,
                category,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
