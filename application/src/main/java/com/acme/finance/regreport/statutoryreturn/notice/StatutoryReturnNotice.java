package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One statutory return notice, with what the planners need to act on it. */
public final class StatutoryReturnNotice {
    private String code;
    private String name;
    private final double interestRate;
    private int expiresAt;
    private double rate;
    private int limit;
    private final boolean approved;
    private final List<String> tags;
    private int revision;
    private final String ledgerCode;
    private StatutoryReturnNoticeStatus status;

    public StatutoryReturnNotice(
            String code,
            String name,
            double interestRate,
            int expiresAt,
            double rate,
            int limit,
            boolean approved,
            List<String> tags,
            int revision,
            String ledgerCode,
            StatutoryReturnNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.expiresAt = expiresAt;
        this.rate = rate;
        this.limit = limit;
        this.approved = approved;
        this.tags = tags;
        this.revision = revision;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public StatutoryReturnNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnNoticeStatus status) {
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

    public boolean canMoveTo(StatutoryReturnNoticeStatus next) {
        switch (status) {
            case NEW -> {
                return next == StatutoryReturnNoticeStatus.DONE;
            }
            case QUEUED -> {
                return next == StatutoryReturnNoticeStatus.FAILED;
            }
            case RUNNING -> {
                return next == StatutoryReturnNoticeStatus.DONE || next == StatutoryReturnNoticeStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "statutory return notice", code);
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
        return Math.round((rate + (double) revision) * 100.0) / 100.0;
    }

    public StatutoryReturnNotice copy() {
        return new StatutoryReturnNotice(
                code,
                name,
                interestRate,
                expiresAt,
                rate,
                limit,
                approved,
                tags,
                revision,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
