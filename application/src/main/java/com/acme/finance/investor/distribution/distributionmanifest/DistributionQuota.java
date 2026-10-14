package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A distribution quota. Its code is unique within a tenant. */
public final class DistributionQuota {
    private String code;
    private String label;
    private final int retries;
    private final List<String> tags;
    private int endsAt;
    private final int tenorDays;
    private String summary;
    private final double cost;
    private final double weight;
    private DistributionQuotaStatus status;

    public DistributionQuota(
            String code,
            String label,
            int retries,
            List<String> tags,
            int endsAt,
            int tenorDays,
            String summary,
            double cost,
            double weight,
            DistributionQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.tags = tags;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.summary = summary;
        this.cost = cost;
        this.weight = weight;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getCost() {
        return cost;
    }

    public double getWeight() {
        return weight;
    }

    public DistributionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionQuotaStatus status) {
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

    public boolean canMoveTo(DistributionQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DistributionQuotaStatus.APPROVED;
            }
            case APPROVED -> {
                return next == DistributionQuotaStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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
        return Math.round((cost - (double) endsAt) * 100.0) / 100.0;
    }

    public DistributionQuota copy() {
        return new DistributionQuota(code, label, retries, tags, endsAt, tenorDays, summary, cost, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
