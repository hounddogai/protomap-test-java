package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a adaptive exposure metric and its current status. */
public final class AdaptiveExposureMetric {
    private String code;
    private final String label;
    private int startsAt;
    private final boolean pinned;
    private final List<String> tags;
    private String fiscalPeriod;
    private final double cost;
    private String costCenter;
    private final String glAccount;
    private final String timezone;
    private double margin;
    private AdaptiveExposureMetricStatus status;

    public AdaptiveExposureMetric(
            String code,
            String label,
            int startsAt,
            boolean pinned,
            List<String> tags,
            String fiscalPeriod,
            double cost,
            String costCenter,
            String glAccount,
            String timezone,
            double margin,
            AdaptiveExposureMetricStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.cost = cost;
        this.costCenter = costCenter;
        this.glAccount = glAccount;
        this.timezone = timezone;
        this.margin = margin;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getCost() {
        return cost;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public AdaptiveExposureMetricStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveExposureMetricStatus status) {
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

    public boolean canMoveTo(AdaptiveExposureMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveExposureMetricStatus.APPROVED;
            }
            case APPROVED -> {
                return next == AdaptiveExposureMetricStatus.REJECTED || next == AdaptiveExposureMetricStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AdaptiveExposureMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveExposureMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive exposure metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double netVolume() {
        return Math.round((cost + margin) * 100.0) / 100.0;
    }

    public AdaptiveExposureMetric copy() {
        return new AdaptiveExposureMetric(
                code,
                label,
                startsAt,
                pinned,
                tags,
                fiscalPeriod,
                cost,
                costCenter,
                glAccount,
                timezone,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
