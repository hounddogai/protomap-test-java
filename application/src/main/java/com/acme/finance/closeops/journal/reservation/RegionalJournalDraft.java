package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.text.Text;

/** One regional journal draft, with what the planners need to act on it. */
public final class RegionalJournalDraft {
    private final String code;
    private String title;
    private String channel;
    private final double threshold;
    private final String locale;
    private final int attempts;
    private final boolean pinned;
    private final double ratio;
    private RegionalJournalDraftStatus status;

    public RegionalJournalDraft(
            String code,
            String title,
            String channel,
            double threshold,
            String locale,
            int attempts,
            boolean pinned,
            double ratio,
            RegionalJournalDraftStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.threshold = threshold;
        this.locale = locale;
        this.attempts = attempts;
        this.pinned = pinned;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLocale() {
        return locale;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRatio() {
        return ratio;
    }

    public RegionalJournalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalJournalDraftStatus status) {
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

    public boolean canMoveTo(RegionalJournalDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalJournalDraftStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalJournalDraftStatus.SUSPENDED;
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

    public void moveTo(RegionalJournalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional journal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional journal draft", code);
    }

    public double adjustedLoad() {
        return Math.round((threshold + ratio) * 100.0) / 100.0;
    }

    public RegionalJournalDraft copy() {
        return new RegionalJournalDraft(code, title, channel, threshold, locale, attempts, pinned, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
