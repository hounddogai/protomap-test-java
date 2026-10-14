package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A filing estimate. Its code is unique within a tenant. */
public final class FilingEstimate {
    private String code;
    private final String title;
    private final String reviewer;
    private String fiscalPeriod;
    private final Map<String, String> attributes;
    private final String locale;
    private final String summary;
    private final int quantity;
    private FilingEstimateStatus status;

    public FilingEstimate(
            String code,
            String title,
            String reviewer,
            String fiscalPeriod,
            Map<String, String> attributes,
            String locale,
            String summary,
            int quantity,
            FilingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.locale = locale;
        this.summary = summary;
        this.quantity = quantity;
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

    public String getReviewer() {
        return reviewer;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public String getSummary() {
        return summary;
    }

    public int getQuantity() {
        return quantity;
    }

    public FilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(FilingEstimateStatus status) {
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

    public boolean canMoveTo(FilingEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FilingEstimateStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FilingEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double measuredValue() {
        return (double) quantity;
    }

    public FilingEstimate copy() {
        return new FilingEstimate(code, title, reviewer, fiscalPeriod, attributes, locale, summary, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
