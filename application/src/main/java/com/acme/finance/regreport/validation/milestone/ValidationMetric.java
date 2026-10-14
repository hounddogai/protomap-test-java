package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation metric as the validation team keeps it. */
public final class ValidationMetric {
    private final String code;
    private String title;
    private final String description;
    private int revision;
    private final String segment;
    private final List<String> tags;
    private double ratio;
    private final String timezone;
    private ValidationMetricStatus status;

    public ValidationMetric(
            String code,
            String title,
            String description,
            int revision,
            String segment,
            List<String> tags,
            double ratio,
            String timezone,
            ValidationMetricStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.revision = revision;
        this.segment = segment;
        this.tags = tags;
        this.ratio = ratio;
        this.timezone = timezone;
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

    public String getDescription() {
        return description;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSegment() {
        return segment;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getTimezone() {
        return timezone;
    }

    public ValidationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ValidationMetricStatus.RESOLVED || next == ValidationMetricStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "validation metric", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round(((double) revision + ratio) * 100.0) / 100.0;
    }

    public ValidationMetric copy() {
        return new ValidationMetric(code, title, description, revision, segment, tags, ratio, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
