package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One seasonal provision profile, with what the planners need to act on it. */
public final class SeasonalProvisionProfile {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final double exposure;
    private final List<String> tags;
    private final double threshold;
    private final String reviewer;
    private final int graceDays;
    private final double score;
    private SeasonalProvisionProfileStatus status;

    public SeasonalProvisionProfile(
            String code,
            String label,
            String fiscalPeriod,
            double exposure,
            List<String> tags,
            double threshold,
            String reviewer,
            int graceDays,
            double score,
            SeasonalProvisionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.exposure = exposure;
        this.tags = tags;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getExposure() {
        return exposure;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public SeasonalProvisionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalProvisionProfileStatus status) {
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

    public boolean canMoveTo(SeasonalProvisionProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SeasonalProvisionProfileStatus.PUBLISHED || next == SeasonalProvisionProfileStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == SeasonalProvisionProfileStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == SeasonalProvisionProfileStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalProvisionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal provision profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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
        return Math.round((exposure - threshold) * 100.0) / 100.0;
    }

    public SeasonalProvisionProfile copy() {
        return new SeasonalProvisionProfile(
                code,
                label,
                fiscalPeriod,
                exposure,
                tags,
                threshold,
                reviewer,
                graceDays,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
