package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.text.Text;

/** A strict journal preference. Its code is unique within a tenant. */
public final class StrictJournalPreference {
    private final String code;
    private final String title;
    private final String currency;
    private final int windowDays;
    private final String unit;
    private final String channel;
    private StrictJournalPreferenceStatus status;

    public StrictJournalPreference(
            String code,
            String title,
            String currency,
            int windowDays,
            String unit,
            String channel,
            StrictJournalPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.windowDays = windowDays;
        this.unit = unit;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getUnit() {
        return unit;
    }

    public String getChannel() {
        return channel;
    }

    public StrictJournalPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(StrictJournalPreferenceStatus status) {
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

    public boolean canMoveTo(StrictJournalPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictJournalPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict journal preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict journal preference", code);
    }

    public double measuredValue() {
        return (double) windowDays;
    }

    public StrictJournalPreference copy() {
        return new StrictJournalPreference(code, title, currency, windowDays, unit, channel, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
