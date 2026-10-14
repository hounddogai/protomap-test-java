package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A strict tax return review. Its code is unique within a tenant. */
public final class StrictTaxReturnReview {
    private final String code;
    private final String title;
    private int updatedAt;
    private final double score;
    private final List<String> tags;
    private final int retries;
    private final double ratio;
    private StrictTaxReturnReviewStatus status;

    public StrictTaxReturnReview(
            String code,
            String title,
            int updatedAt,
            double score,
            List<String> tags,
            int retries,
            double ratio,
            StrictTaxReturnReviewStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.score = score;
        this.tags = tags;
        this.retries = retries;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRetries() {
        return retries;
    }

    public double getRatio() {
        return ratio;
    }

    public StrictTaxReturnReviewStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxReturnReviewStatus status) {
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

    public boolean canMoveTo(StrictTaxReturnReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StrictTaxReturnReviewStatus.CLOSED;
            }
            case PENDING -> {
                return next == StrictTaxReturnReviewStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StrictTaxReturnReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax return review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double weightedTotal() {
        return Math.round((score + ratio) * 100.0) / 100.0;
    }

    public StrictTaxReturnReview copy() {
        return new StrictTaxReturnReview(code, title, updatedAt, score, tags, retries, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
