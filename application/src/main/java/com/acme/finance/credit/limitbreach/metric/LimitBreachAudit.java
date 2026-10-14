package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a limit breach audit and its current status. */
public final class LimitBreachAudit {
    private final String code;
    private final String title;
    private final int sequence;
    private final double margin;
    private final String notes;
    private final String timezone;
    private int revision;
    private final List<String> tags;
    private LimitBreachAuditStatus status;

    public LimitBreachAudit(
            String code,
            String title,
            int sequence,
            double margin,
            String notes,
            String timezone,
            int revision,
            List<String> tags,
            LimitBreachAuditStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.margin = margin;
        this.notes = notes;
        this.timezone = timezone;
        this.revision = revision;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMargin() {
        return margin;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public List<String> getTags() {
        return tags;
    }

    public LimitBreachAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachAuditStatus status) {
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

    public boolean canMoveTo(LimitBreachAuditStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LimitBreachAuditStatus.DRAINING;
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
                return next == LimitBreachAuditStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(margin * (double) revision * 100.0) / 100.0;
    }

    public LimitBreachAudit copy() {
        return new LimitBreachAudit(code, title, sequence, margin, notes, timezone, revision, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
