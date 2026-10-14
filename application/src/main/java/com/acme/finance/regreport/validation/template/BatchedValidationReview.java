package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched validation review. Its code is unique within a tenant. */
public final class BatchedValidationReview {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final double discount;
    private final String segment;
    private BatchedValidationReviewStatus status;

    public BatchedValidationReview(
            String code,
            String label,
            List<String> tags,
            double discount,
            String segment,
            BatchedValidationReviewStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.discount = discount;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public String getSegment() {
        return segment;
    }

    public BatchedValidationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedValidationReviewStatus status) {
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

    public boolean canMoveTo(BatchedValidationReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedValidationReviewStatus.ACTIVE;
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
                return next == BatchedValidationReviewStatus.SUSPENDED || next == BatchedValidationReviewStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BatchedValidationReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedValidationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched validation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched validation review", code);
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
        return discount;
    }

    public BatchedValidationReview copy() {
        return new BatchedValidationReview(code, label, tags, discount, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
