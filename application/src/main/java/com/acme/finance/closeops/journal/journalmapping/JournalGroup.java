package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;

/** One journal group, with what the planners need to act on it. */
public final class JournalGroup {
    private final String code;
    private final String title;
    private int version;
    private final String channel;
    private final double ceiling;
    private final String externalRef;
    private final int capacity;
    private final double budget;
    private final double fxRate;
    private final boolean archived;
    private final int durationMinutes;
    private JournalGroupStatus status;

    public JournalGroup(
            String code,
            String title,
            int version,
            String channel,
            double ceiling,
            String externalRef,
            int capacity,
            double budget,
            double fxRate,
            boolean archived,
            int durationMinutes,
            JournalGroupStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.channel = channel;
        this.ceiling = ceiling;
        this.externalRef = externalRef;
        this.capacity = capacity;
        this.budget = budget;
        this.fxRate = fxRate;
        this.archived = archived;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChannel() {
        return channel;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBudget() {
        return budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public JournalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(JournalGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == JournalGroupStatus.VALIDATED || next == JournalGroupStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == JournalGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == JournalGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(JournalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "journal group", code);
    }

    public double netVolume() {
        return Math.round((fxRate - (double) durationMinutes) * 100.0) / 100.0;
    }

    public JournalGroup copy() {
        return new JournalGroup(
                code,
                title,
                version,
                channel,
                ceiling,
                externalRef,
                capacity,
                budget,
                fxRate,
                archived,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
