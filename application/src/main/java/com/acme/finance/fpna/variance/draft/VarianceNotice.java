package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a variance notice and its current status. */
public final class VarianceNotice {
    private final String code;
    private final String title;
    private final String entityCode;
    private final String reviewer;
    private final double exposure;
    private int revision;
    private final double margin;
    private final String label;
    private final List<String> tags;
    private final double discount;
    private final String ownerId;
    private VarianceNoticeStatus status;

    public VarianceNotice(
            String code,
            String title,
            String entityCode,
            String reviewer,
            double exposure,
            int revision,
            double margin,
            String label,
            List<String> tags,
            double discount,
            String ownerId,
            VarianceNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.revision = revision;
        this.margin = margin;
        this.label = label;
        this.tags = tags;
        this.discount = discount;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMargin() {
        return margin;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public VarianceNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceNoticeStatus status) {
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

    public boolean canMoveTo(VarianceNoticeStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == VarianceNoticeStatus.COMPLETED || next == VarianceNoticeStatus.CANCELLED;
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

    public void moveTo(VarianceNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((margin + (double) revision) * 100.0) / 100.0;
    }

    public VarianceNotice copy() {
        return new VarianceNotice(
                code,
                title,
                entityCode,
                reviewer,
                exposure,
                revision,
                margin,
                label,
                tags,
                discount,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
