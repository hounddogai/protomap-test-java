package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A regional submission tier as the submission team keeps it. */
public final class RegionalSubmissionTier {
    private final String code;
    private final String title;
    private final String entityCode;
    private final int retries;
    private final List<String> tags;
    private final String counterparty;
    private final double maximum;
    private int endsAt;
    private final String unit;
    private final double threshold;
    private final String phone;
    private RegionalSubmissionTierStatus status;

    public RegionalSubmissionTier(
            String code,
            String title,
            String entityCode,
            int retries,
            List<String> tags,
            String counterparty,
            double maximum,
            int endsAt,
            String unit,
            double threshold,
            String phone,
            RegionalSubmissionTierStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.retries = retries;
        this.tags = tags;
        this.counterparty = counterparty;
        this.maximum = maximum;
        this.endsAt = endsAt;
        this.unit = unit;
        this.threshold = threshold;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getPhone() {
        return phone;
    }

    public RegionalSubmissionTierStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalSubmissionTierStatus status) {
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

    public boolean canMoveTo(RegionalSubmissionTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RegionalSubmissionTierStatus.REJECTED || next == RegionalSubmissionTierStatus.WITHDRAWN;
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

    public void moveTo(RegionalSubmissionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional submission tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional submission tier", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round(((double) retries + (double) endsAt) * 100.0) / 100.0;
    }

    public RegionalSubmissionTier copy() {
        return new RegionalSubmissionTier(
                code,
                title,
                entityCode,
                retries,
                tags,
                counterparty,
                maximum,
                endsAt,
                unit,
                threshold,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
