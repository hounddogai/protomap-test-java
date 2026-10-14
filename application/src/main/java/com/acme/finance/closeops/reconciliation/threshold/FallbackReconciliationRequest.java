package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One fallback reconciliation request, with what the planners need to act on it. */
public final class FallbackReconciliationRequest {
    private String code;
    private String title;
    private final String source;
    private final String label;
    private final List<String> tags;
    private final double budget;
    private final int batchSize;
    private double minimum;
    private double principal;
    private final String summary;
    private FallbackReconciliationRequestStatus status;

    public FallbackReconciliationRequest(
            String code,
            String title,
            String source,
            String label,
            List<String> tags,
            double budget,
            int batchSize,
            double minimum,
            double principal,
            String summary,
            FallbackReconciliationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.label = label;
        this.tags = tags;
        this.budget = budget;
        this.batchSize = batchSize;
        this.minimum = minimum;
        this.principal = principal;
        this.summary = summary;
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

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getSummary() {
        return summary;
    }

    public FallbackReconciliationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReconciliationRequestStatus status) {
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

    public boolean canMoveTo(FallbackReconciliationRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackReconciliationRequestStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == FallbackReconciliationRequestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackReconciliationRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReconciliationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback reconciliation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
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
        return Math.round((budget - (double) batchSize) * 100.0) / 100.0;
    }

    public FallbackReconciliationRequest copy() {
        return new FallbackReconciliationRequest(
                code,
                title,
                source,
                label,
                tags,
                budget,
                batchSize,
                minimum,
                principal,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
