package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a submission slot and its current status. */
public final class SubmissionSlot {
    private final String code;
    private final String name;
    private final String category;
    private final String entityCode;
    private final String costCenter;
    private int updatedAt;
    private final boolean archived;
    private final List<String> tags;
    private SubmissionSlotStatus status;

    public SubmissionSlot(
            String code,
            String name,
            String category,
            String entityCode,
            String costCenter,
            int updatedAt,
            boolean archived,
            List<String> tags,
            SubmissionSlotStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.entityCode = entityCode;
        this.costCenter = costCenter;
        this.updatedAt = updatedAt;
        this.archived = archived;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public List<String> getTags() {
        return tags;
    }

    public SubmissionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionSlotStatus status) {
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

    public boolean canMoveTo(SubmissionSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SubmissionSlotStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == SubmissionSlotStatus.COMPLETED || next == SubmissionSlotStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SubmissionSlotStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public SubmissionSlot copy() {
        return new SubmissionSlot(code, name, category, entityCode, costCenter, updatedAt, archived, tags, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
