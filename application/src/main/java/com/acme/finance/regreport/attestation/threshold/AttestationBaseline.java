package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One attestation baseline, with what the planners need to act on it. */
public final class AttestationBaseline {
    private final String code;
    private String name;
    private double fxRate;
    private final int windowDays;
    private int startsAt;
    private String ledgerCode;
    private final String title;
    private final String region;
    private final List<String> tags;
    private AttestationBaselineStatus status;

    public AttestationBaseline(
            String code,
            String name,
            double fxRate,
            int windowDays,
            int startsAt,
            String ledgerCode,
            String title,
            String region,
            List<String> tags,
            AttestationBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.title = title;
        this.region = region;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public List<String> getTags() {
        return tags;
    }

    public AttestationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationBaselineStatus status) {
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

    public boolean canMoveTo(AttestationBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AttestationBaselineStatus.VALIDATED;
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

    public void moveTo(AttestationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(((double) startsAt + fxRate) * 100.0) / 100.0;
    }

    public AttestationBaseline copy() {
        return new AttestationBaseline(
                code,
                name,
                fxRate,
                windowDays,
                startsAt,
                ledgerCode,
                title,
                region,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
