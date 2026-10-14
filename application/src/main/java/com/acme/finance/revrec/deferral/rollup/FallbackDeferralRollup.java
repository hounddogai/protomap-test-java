package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a fallback deferral rollup and its current status. */
public final class FallbackDeferralRollup {
    private String code;
    private final String title;
    private double ratio;
    private final String category;
    private final List<String> tags;
    private final double fxRate;
    private String externalRef;
    private final boolean visible;
    private int version;
    private final double ceiling;
    private final String timezone;
    private FallbackDeferralRollupStatus status;

    public FallbackDeferralRollup(
            String code,
            String title,
            double ratio,
            String category,
            List<String> tags,
            double fxRate,
            String externalRef,
            boolean visible,
            int version,
            double ceiling,
            String timezone,
            FallbackDeferralRollupStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.category = category;
        this.tags = tags;
        this.fxRate = fxRate;
        this.externalRef = externalRef;
        this.visible = visible;
        this.version = version;
        this.ceiling = ceiling;
        this.timezone = timezone;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getTimezone() {
        return timezone;
    }

    public FallbackDeferralRollupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDeferralRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackDeferralRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackDeferralRollupStatus.WARMING || next == FallbackDeferralRollupStatus.READY;
            }
            case WARMING -> {
                return next == FallbackDeferralRollupStatus.READY || next == FallbackDeferralRollupStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FallbackDeferralRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDeferralRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback deferral rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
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

    public double effectiveTotal() {
        return Math.round(ratio * fxRate * 100.0) / 100.0;
    }

    public FallbackDeferralRollup copy() {
        return new FallbackDeferralRollup(
                code,
                title,
                ratio,
                category,
                tags,
                fxRate,
                externalRef,
                visible,
                version,
                ceiling,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
