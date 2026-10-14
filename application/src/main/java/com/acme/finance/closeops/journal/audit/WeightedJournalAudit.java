package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a weighted journal audit and its current status. */
public final class WeightedJournalAudit {
    private final String code;
    private final String title;
    private final int retries;
    private final List<String> tags;
    private final boolean approved;
    private final double rate;
    private final int windowDays;
    private final double ratio;
    private final double fxRate;
    private final int sequence;
    private int startsAt;
    private WeightedJournalAuditStatus status;

    public WeightedJournalAudit(
            String code,
            String title,
            int retries,
            List<String> tags,
            boolean approved,
            double rate,
            int windowDays,
            double ratio,
            double fxRate,
            int sequence,
            int startsAt,
            WeightedJournalAuditStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.tags = tags;
        this.approved = approved;
        this.rate = rate;
        this.windowDays = windowDays;
        this.ratio = ratio;
        this.fxRate = fxRate;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRate() {
        return rate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRatio() {
        return ratio;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public WeightedJournalAuditStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedJournalAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedJournalAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == WeightedJournalAuditStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == WeightedJournalAuditStatus.COMPLETED || next == WeightedJournalAuditStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WeightedJournalAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedJournalAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted journal audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted journal audit", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(((double) windowDays + (double) retries) * 100.0) / 100.0;
    }

    public WeightedJournalAudit copy() {
        return new WeightedJournalAudit(
                code,
                title,
                retries,
                tags,
                approved,
                rate,
                windowDays,
                ratio,
                fxRate,
                sequence,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
