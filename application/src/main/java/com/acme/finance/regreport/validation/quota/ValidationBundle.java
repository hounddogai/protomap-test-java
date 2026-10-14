package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation bundle. Its code is unique within a tenant. */
public final class ValidationBundle {
    private String code;
    private String name;
    private String title;
    private String segment;
    private final int limit;
    private final List<String> tags;
    private final String fiscalPeriod;
    private final double ratio;
    private final boolean archived;
    private ValidationBundleStatus status;

    public ValidationBundle(
            String code,
            String name,
            String title,
            String segment,
            int limit,
            List<String> tags,
            String fiscalPeriod,
            double ratio,
            boolean archived,
            ValidationBundleStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.segment = segment;
        this.limit = limit;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.ratio = ratio;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getLimit() {
        return limit;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isArchived() {
        return archived;
    }

    public ValidationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationBundleStatus status) {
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

    public boolean canMoveTo(ValidationBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ValidationBundleStatus.IN_PROGRESS || next == ValidationBundleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ValidationBundleStatus.IN_PROGRESS || next == ValidationBundleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ValidationBundleStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ValidationBundleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ValidationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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
        return Math.round(((double) limit - ratio) * 100.0) / 100.0;
    }

    public ValidationBundle copy() {
        return new ValidationBundle(code, name, title, segment, limit, tags, fiscalPeriod, ratio, archived, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
