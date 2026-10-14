package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped forecast batch as the forecast team keeps it. */
public final class CappedForecastBatch {
    private final String code;
    private String name;
    private double fxRate;
    private int limit;
    private String reviewer;
    private final String locale;
    private final String costCenter;
    private final String label;
    private final List<String> tags;
    private final int windowDays;
    private final String fiscalPeriod;
    private CappedForecastBatchStatus status;

    public CappedForecastBatch(
            String code,
            String name,
            double fxRate,
            int limit,
            String reviewer,
            String locale,
            String costCenter,
            String label,
            List<String> tags,
            int windowDays,
            String fiscalPeriod,
            CappedForecastBatchStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.limit = limit;
        this.reviewer = reviewer;
        this.locale = locale;
        this.costCenter = costCenter;
        this.label = label;
        this.tags = tags;
        this.windowDays = windowDays;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public CappedForecastBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CappedForecastBatchStatus status) {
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

    public boolean canMoveTo(CappedForecastBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedForecastBatchStatus.APPROVED || next == CappedForecastBatchStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CappedForecastBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped forecast batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped forecast batch", code);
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
        return Math.round(((double) limit - fxRate) * 100.0) / 100.0;
    }

    public CappedForecastBatch copy() {
        return new CappedForecastBatch(
                code,
                name,
                fxRate,
                limit,
                reviewer,
                locale,
                costCenter,
                label,
                tags,
                windowDays,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
