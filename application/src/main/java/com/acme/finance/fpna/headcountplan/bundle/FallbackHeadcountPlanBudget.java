package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A fallback headcount plan budget. Its code is unique within a tenant. */
public final class FallbackHeadcountPlanBudget {
    private String code;
    private String title;
    private String category;
    private final String locale;
    private final List<String> tags;
    private final boolean archived;
    private double discount;
    private final String entityCode;
    private double threshold;
    private FallbackHeadcountPlanBudgetStatus status;

    public FallbackHeadcountPlanBudget(
            String code,
            String title,
            String category,
            String locale,
            List<String> tags,
            boolean archived,
            double discount,
            String entityCode,
            double threshold,
            FallbackHeadcountPlanBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.locale = locale;
        this.tags = tags;
        this.archived = archived;
        this.discount = discount;
        this.entityCode = entityCode;
        this.threshold = threshold;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocale() {
        return locale;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public FallbackHeadcountPlanBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanBudgetStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == FallbackHeadcountPlanBudgetStatus.ACTIVE || next == FallbackHeadcountPlanBudgetStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == FallbackHeadcountPlanBudgetStatus.SUSPENDED || next == FallbackHeadcountPlanBudgetStatus.CLOSED;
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

    public void moveTo(FallbackHeadcountPlanBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan budget %s cannot move from %s to %s", code, status, next));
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

    public double adjustedExposure() {
        return Math.round(discount * threshold * 100.0) / 100.0;
    }

    public FallbackHeadcountPlanBudget copy() {
        return new FallbackHeadcountPlanBudget(
                code,
                title,
                category,
                locale,
                tags,
                archived,
                discount,
                entityCode,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
