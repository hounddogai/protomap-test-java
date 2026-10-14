package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;

/** A legacy statutory return entry as the statutory return team keeps it. */
public final class LegacyStatutoryReturnEntry {
    private String code;
    private String title;
    private int retries;
    private String contactEmail;
    private final double interestRate;
    private final String timezone;
    private final String notes;
    private final String channel;
    private LegacyStatutoryReturnEntryStatus status;

    public LegacyStatutoryReturnEntry(
            String code,
            String title,
            int retries,
            String contactEmail,
            double interestRate,
            String timezone,
            String notes,
            String channel,
            LegacyStatutoryReturnEntryStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
        this.timezone = timezone;
        this.notes = notes;
        this.channel = channel;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getNotes() {
        return notes;
    }

    public String getChannel() {
        return channel;
    }

    public LegacyStatutoryReturnEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyStatutoryReturnEntryStatus status) {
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

    public boolean canMoveTo(LegacyStatutoryReturnEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LegacyStatutoryReturnEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyStatutoryReturnEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy statutory return entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy statutory return entry", code);
    }

    public double weightedVolume() {
        return Math.round((double) retries * interestRate * 100.0) / 100.0;
    }

    public LegacyStatutoryReturnEntry copy() {
        return new LegacyStatutoryReturnEntry(
                code,
                title,
                retries,
                contactEmail,
                interestRate,
                timezone,
                notes,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
