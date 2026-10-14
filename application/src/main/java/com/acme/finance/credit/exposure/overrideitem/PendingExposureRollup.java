package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending exposure rollup as the exposure team keeps it. */
public final class PendingExposureRollup {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double score;
    private final double ratio;
    private final int attempts;
    private final List<String> tags;
    private final double rate;
    private final String contactEmail;
    private int revision;
    private final String glAccount;
    private PendingExposureRollupStatus status;

    public PendingExposureRollup(
            String code,
            String label,
            int graceDays,
            double score,
            double ratio,
            int attempts,
            List<String> tags,
            double rate,
            String contactEmail,
            int revision,
            String glAccount,
            PendingExposureRollupStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.score = score;
        this.ratio = ratio;
        this.attempts = attempts;
        this.tags = tags;
        this.rate = rate;
        this.contactEmail = contactEmail;
        this.revision = revision;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public double getRatio() {
        return ratio;
    }

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getRate() {
        return rate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PendingExposureRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PendingExposureRollupStatus status) {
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

    public boolean canMoveTo(PendingExposureRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingExposureRollupStatus.APPROVED || next == PendingExposureRollupStatus.REJECTED;
            }
            case APPROVED -> {
                return next == PendingExposureRollupStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingExposureRollupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingExposureRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending exposure rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending exposure rollup", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) graceDays - score) * 100.0) / 100.0;
    }

    public PendingExposureRollup copy() {
        return new PendingExposureRollup(
                code,
                label,
                graceDays,
                score,
                ratio,
                attempts,
                tags,
                rate,
                contactEmail,
                revision,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
