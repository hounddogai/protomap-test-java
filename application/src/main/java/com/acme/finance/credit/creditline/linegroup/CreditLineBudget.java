package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One credit line budget, with what the planners need to act on it. */
public final class CreditLineBudget {
    private final String code;
    private final String title;
    private final double floorValue;
    private int batchSize;
    private int endsAt;
    private String summary;
    private final Map<String, String> attributes;
    private final String costCenter;
    private final boolean active;
    private final int limit;
    private final List<String> tags;
    private CreditLineBudgetStatus status;

    public CreditLineBudget(
            String code,
            String title,
            double floorValue,
            int batchSize,
            int endsAt,
            String summary,
            Map<String, String> attributes,
            String costCenter,
            boolean active,
            int limit,
            List<String> tags,
            CreditLineBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
        this.summary = summary;
        this.attributes = attributes;
        this.costCenter = costCenter;
        this.active = active;
        this.limit = limit;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isActive() {
        return active;
    }

    public int getLimit() {
        return limit;
    }

    public List<String> getTags() {
        return tags;
    }

    public CreditLineBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CreditLineBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CreditLineBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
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

    public double weightedExposure() {
        return Math.round(((double) endsAt - (double) batchSize) * 100.0) / 100.0;
    }

    public CreditLineBudget copy() {
        return new CreditLineBudget(
                code,
                title,
                floorValue,
                batchSize,
                endsAt,
                summary,
                attributes,
                costCenter,
                active,
                limit,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
