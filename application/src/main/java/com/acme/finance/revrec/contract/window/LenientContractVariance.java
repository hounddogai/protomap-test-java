package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a lenient contract variance and its current status. */
public final class LenientContractVariance {
    private String code;
    private String title;
    private final List<String> tags;
    private final double approvalLimit;
    private final double maximum;
    private final boolean pinned;
    private final String fiscalPeriod;
    private int version;
    private final int attempts;
    private final double taxRate;
    private int startsAt;
    private LenientContractVarianceStatus status;

    public LenientContractVariance(
            String code,
            String title,
            List<String> tags,
            double approvalLimit,
            double maximum,
            boolean pinned,
            String fiscalPeriod,
            int version,
            int attempts,
            double taxRate,
            int startsAt,
            LenientContractVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.approvalLimit = approvalLimit;
        this.maximum = maximum;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.version = version;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.startsAt = startsAt;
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

    public List<String> getTags() {
        return tags;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public LenientContractVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientContractVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientContractVarianceStatus.PENDING;
            }
            case PENDING -> {
                return next == LenientContractVarianceStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LenientContractVarianceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LenientContractVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedExposure() {
        return Math.round(((double) attempts - (double) startsAt) * 100.0) / 100.0;
    }

    public LenientContractVariance copy() {
        return new LenientContractVariance(
                code,
                title,
                tags,
                approvalLimit,
                maximum,
                pinned,
                fiscalPeriod,
                version,
                attempts,
                taxRate,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
