package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One attestation bundle, with what the planners need to act on it. */
public final class AttestationBundle {
    private String code;
    private String title;
    private final double interestRate;
    private final List<String> tags;
    private final double ceiling;
    private AttestationBundleStatus status;

    public AttestationBundle(
            String code,
            String title,
            double interestRate,
            List<String> tags,
            double ceiling,
            AttestationBundleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.tags = tags;
        this.ceiling = ceiling;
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

    public double getInterestRate() {
        return interestRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AttestationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationBundleStatus status) {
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

    public boolean canMoveTo(AttestationBundleStatus next) {
        switch (status) {
            case NEW -> {
                return next == AttestationBundleStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AttestationBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AttestationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double netExposure() {
        return Math.round((interestRate - ceiling) * 100.0) / 100.0;
    }

    public AttestationBundle copy() {
        return new AttestationBundle(code, title, interestRate, tags, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
