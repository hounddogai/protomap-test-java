package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One strict forecast metric, with what the planners need to act on it. */
public final class StrictForecastMetric {
    private String code;
    private String title;
    private String invoiceRef;
    private final double rate;
    private final List<String> tags;
    private final String label;
    private int sequence;
    private final String description;
    private int expiresAt;
    private final String name;
    private StrictForecastMetricStatus status;

    public StrictForecastMetric(
            String code,
            String title,
            String invoiceRef,
            double rate,
            List<String> tags,
            String label,
            int sequence,
            String description,
            int expiresAt,
            String name,
            StrictForecastMetricStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.rate = rate;
        this.tags = tags;
        this.label = label;
        this.sequence = sequence;
        this.description = description;
        this.expiresAt = expiresAt;
        this.name = name;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getDescription() {
        return description;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getName() {
        return name;
    }

    public StrictForecastMetricStatus getStatus() {
        return status;
    }

    public void setStatus(StrictForecastMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictForecastMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictForecastMetricStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictForecastMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict forecast metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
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

    public double projectedLoad() {
        return Math.round(rate * (double) expiresAt * 100.0) / 100.0;
    }

    public StrictForecastMetric copy() {
        return new StrictForecastMetric(
                code,
                title,
                invoiceRef,
                rate,
                tags,
                label,
                sequence,
                description,
                expiresAt,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
