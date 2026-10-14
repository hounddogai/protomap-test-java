package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a strict tax return policy and its current status. */
public final class StrictTaxReturnPolicy {
    private String code;
    private String title;
    private final double score;
    private final boolean active;
    private int priority;
    private final boolean visible;
    private double approvalLimit;
    private final int capacity;
    private final String region;
    private final List<String> tags;
    private String locale;
    private StrictTaxReturnPolicyStatus status;

    public StrictTaxReturnPolicy(
            String code,
            String title,
            double score,
            boolean active,
            int priority,
            boolean visible,
            double approvalLimit,
            int capacity,
            String region,
            List<String> tags,
            String locale,
            StrictTaxReturnPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.active = active;
        this.priority = priority;
        this.visible = visible;
        this.approvalLimit = approvalLimit;
        this.capacity = capacity;
        this.region = region;
        this.tags = tags;
        this.locale = locale;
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

    public double getScore() {
        return score;
    }

    public boolean isActive() {
        return active;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRegion() {
        return region;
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

    public StrictTaxReturnPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxReturnPolicyStatus status) {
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

    public boolean canMoveTo(StrictTaxReturnPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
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
                return next == StrictTaxReturnPolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictTaxReturnPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax return policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double projectedTotal() {
        return Math.round(((double) priority - score) * 100.0) / 100.0;
    }

    public StrictTaxReturnPolicy copy() {
        return new StrictTaxReturnPolicy(
                code,
                title,
                score,
                active,
                priority,
                visible,
                approvalLimit,
                capacity,
                region,
                tags,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
