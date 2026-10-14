package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A validation batch as the validation team keeps it. */
public final class ValidationBatch {
    private String code;
    private final String label;
    private final String checksum;
    private final Map<String, String> attributes;
    private final String segment;
    private final boolean visible;
    private double score;
    private ValidationBatchStatus status;

    public ValidationBatch(
            String code,
            String label,
            String checksum,
            Map<String, String> attributes,
            String segment,
            boolean visible,
            double score,
            ValidationBatchStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.attributes = attributes;
        this.segment = segment;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public ValidationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationBatchStatus status) {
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

    public boolean canMoveTo(ValidationBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ValidationBatchStatus.SCHEDULED || next == ValidationBatchStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ValidationBatchStatus.IN_PROGRESS || next == ValidationBatchStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ValidationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return score;
    }

    public ValidationBatch copy() {
        return new ValidationBatch(code, label, checksum, attributes, segment, visible, score, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
