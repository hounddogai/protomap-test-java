package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;

/** A regional journal forecast as the journal team keeps it. */
public final class RegionalJournalForecast {
    private String code;
    private final String title;
    private int retries;
    private final int windowDays;
    private final int valueDate;
    private String source;
    private RegionalJournalForecastStatus status;

    public RegionalJournalForecast(
            String code,
            String title,
            int retries,
            int windowDays,
            int valueDate,
            String source,
            RegionalJournalForecastStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.windowDays = windowDays;
        this.valueDate = valueDate;
        this.source = source;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public RegionalJournalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalJournalForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalJournalForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RegionalJournalForecastStatus.READY || next == RegionalJournalForecastStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RegionalJournalForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RegionalJournalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional journal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) windowDays * (double) retries * 100.0) / 100.0;
    }

    public RegionalJournalForecast copy() {
        return new RegionalJournalForecast(code, title, retries, windowDays, valueDate, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
