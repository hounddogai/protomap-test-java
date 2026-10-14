package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a rolling collateral batch and its current status. */
public final class RollingCollateralBatch {
    private final String code;
    private final String label;
    private final String contactEmail;
    private int endsAt;
    private final double maximum;
    private int version;
    private final double interestRate;
    private final String locale;
    private final List<String> tags;
    private final int createdAt;
    private RollingCollateralBatchStatus status;

    public RollingCollateralBatch(
            String code,
            String label,
            String contactEmail,
            int endsAt,
            double maximum,
            int version,
            double interestRate,
            String locale,
            List<String> tags,
            int createdAt,
            RollingCollateralBatchStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.version = version;
        this.interestRate = interestRate;
        this.locale = locale;
        this.tags = tags;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getLocale() {
        return locale;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public RollingCollateralBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCollateralBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingCollateralBatchStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RollingCollateralBatchStatus.REOPENED || next == RollingCollateralBatchStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingCollateralBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling collateral batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling collateral batch", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round((maximum - (double) endsAt) * 100.0) / 100.0;
    }

    public RollingCollateralBatch copy() {
        return new RollingCollateralBatch(
                code,
                label,
                contactEmail,
                endsAt,
                maximum,
                version,
                interestRate,
                locale,
                tags,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
