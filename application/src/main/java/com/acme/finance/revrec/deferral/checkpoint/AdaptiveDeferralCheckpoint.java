package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.text.Text;

/** A adaptive deferral checkpoint. Its code is unique within a tenant. */
public final class AdaptiveDeferralCheckpoint {
    private String code;
    private final String title;
    private double threshold;
    private String source;
    private String summary;
    private final String fiscalPeriod;
    private AdaptiveDeferralCheckpointStatus status;

    public AdaptiveDeferralCheckpoint(
            String code,
            String title,
            double threshold,
            String source,
            String summary,
            String fiscalPeriod,
            AdaptiveDeferralCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.source = source;
        this.summary = summary;
        this.fiscalPeriod = fiscalPeriod;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public AdaptiveDeferralCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDeferralCheckpointStatus status) {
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

    public boolean canMoveTo(AdaptiveDeferralCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveDeferralCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive deferral checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return threshold;
    }

    public AdaptiveDeferralCheckpoint copy() {
        return new AdaptiveDeferralCheckpoint(code, title, threshold, source, summary, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
