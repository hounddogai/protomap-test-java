package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A elimination draft. Its code is unique within a tenant. */
public final class EliminationDraft {
    private final String code;
    private final String title;
    private final double approvalLimit;
    private final List<String> tags;
    private String locale;
    private double maximum;
    private final int priority;
    private String summary;
    private int revision;
    private EliminationDraftStatus status;

    public EliminationDraft(
            String code,
            String title,
            double approvalLimit,
            List<String> tags,
            String locale,
            double maximum,
            int priority,
            String summary,
            int revision,
            EliminationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.tags = tags;
        this.locale = locale;
        this.maximum = maximum;
        this.priority = priority;
        this.summary = summary;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getPriority() {
        return priority;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public EliminationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationDraftStatus status) {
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

    public boolean canMoveTo(EliminationDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == EliminationDraftStatus.IN_PROGRESS || next == EliminationDraftStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == EliminationDraftStatus.IN_PROGRESS || next == EliminationDraftStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == EliminationDraftStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == EliminationDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round((maximum - (double) priority) * 100.0) / 100.0;
    }

    public EliminationDraft copy() {
        return new EliminationDraft(
                code,
                title,
                approvalLimit,
                tags,
                locale,
                maximum,
                priority,
                summary,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
