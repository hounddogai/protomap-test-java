package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive rating cycle. Its code is unique within a tenant. */
public final class AdaptiveRatingCycle {
    private String code;
    private String title;
    private final double approvalLimit;
    private final double minimum;
    private final List<String> tags;
    private AdaptiveRatingCycleStatus status;

    public AdaptiveRatingCycle(
            String code,
            String title,
            double approvalLimit,
            double minimum,
            List<String> tags,
            AdaptiveRatingCycleStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public List<String> getTags() {
        return tags;
    }

    public AdaptiveRatingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingCycleStatus status) {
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

    public boolean canMoveTo(AdaptiveRatingCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveRatingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double weightedExposure() {
        return Math.round((approvalLimit - minimum) * 100.0) / 100.0;
    }

    public AdaptiveRatingCycle copy() {
        return new AdaptiveRatingCycle(code, title, approvalLimit, minimum, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
