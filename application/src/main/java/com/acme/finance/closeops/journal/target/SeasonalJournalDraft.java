package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;

/** A seasonal journal draft as the journal team keeps it. */
public final class SeasonalJournalDraft {
    private String code;
    private String title;
    private final int durationMinutes;
    private int startsAt;
    private String name;
    private final int updatedAt;
    private int bookingDate;
    private final int createdAt;
    private SeasonalJournalDraftStatus status;

    public SeasonalJournalDraft(
            String code,
            String title,
            int durationMinutes,
            int startsAt,
            String name,
            int updatedAt,
            int bookingDate,
            int createdAt,
            SeasonalJournalDraftStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.startsAt = startsAt;
        this.name = name;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public SeasonalJournalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalJournalDraftStatus status) {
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

    public boolean canMoveTo(SeasonalJournalDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalJournalDraftStatus.DRAINING || next == SeasonalJournalDraftStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SeasonalJournalDraftStatus.DRAINING;
            }
            case DRAINING -> {
                return next == SeasonalJournalDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalJournalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal journal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal journal draft", code);
    }

    public double projectedValue() {
        return Math.round(((double) durationMinutes + (double) updatedAt) * 100.0) / 100.0;
    }

    public SeasonalJournalDraft copy() {
        return new SeasonalJournalDraft(
                code,
                title,
                durationMinutes,
                startsAt,
                name,
                updatedAt,
                bookingDate,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
