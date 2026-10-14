package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing summary. Its code is unique within a tenant. */
public final class FilingSummary {
    private final String code;
    private final String title;
    private final List<String> tags;
    private final double ceiling;
    private final boolean approved;
    private final String costCenter;
    private final String region;
    private final double budget;
    private final double fxRate;
    private final String entityCode;
    private final double cost;
    private FilingSummaryStatus status;

    public FilingSummary(
            String code,
            String title,
            List<String> tags,
            double ceiling,
            boolean approved,
            String costCenter,
            String region,
            double budget,
            double fxRate,
            String entityCode,
            double cost,
            FilingSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.ceiling = ceiling;
        this.approved = approved;
        this.costCenter = costCenter;
        this.region = region;
        this.budget = budget;
        this.fxRate = fxRate;
        this.entityCode = entityCode;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getRegion() {
        return region;
    }

    public double getBudget() {
        return budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCost() {
        return cost;
    }

    public FilingSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSummaryStatus status) {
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

    public boolean canMoveTo(FilingSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FilingSummaryStatus.IN_PROGRESS || next == FilingSummaryStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FilingSummaryStatus.COMPLETED || next == FilingSummaryStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FilingSummaryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing summary %s cannot move from %s to %s", code, status, next));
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

    public double weightedTotal() {
        return Math.round((cost + ceiling) * 100.0) / 100.0;
    }

    public FilingSummary copy() {
        return new FilingSummary(
                code,
                title,
                tags,
                ceiling,
                approved,
                costCenter,
                region,
                budget,
                fxRate,
                entityCode,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
