package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One withholding forecast, with what the planners need to act on it. */
public final class WithholdingForecast {
    private final String code;
    private final String title;
    private int valueDate;
    private String reviewer;
    private final List<String> tags;
    private final String segment;
    private int revision;
    private int tenorDays;
    private final double interestRate;
    private WithholdingForecastStatus status;

    public WithholdingForecast(
            String code,
            String title,
            int valueDate,
            String reviewer,
            List<String> tags,
            String segment,
            int revision,
            int tenorDays,
            double interestRate,
            WithholdingForecastStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.reviewer = reviewer;
        this.tags = tags;
        this.segment = segment;
        this.revision = revision;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSegment() {
        return segment;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public WithholdingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == WithholdingForecastStatus.DONE || next == WithholdingForecastStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WithholdingForecastStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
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

    public double adjustedLoad() {
        return Math.round(((double) revision + (double) tenorDays) * 100.0) / 100.0;
    }

    public WithholdingForecast copy() {
        return new WithholdingForecast(
                code,
                title,
                valueDate,
                reviewer,
                tags,
                segment,
                revision,
                tenorDays,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
