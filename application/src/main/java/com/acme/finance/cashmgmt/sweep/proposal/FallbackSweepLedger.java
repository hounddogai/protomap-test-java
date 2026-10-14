package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A fallback sweep ledger. Its code is unique within a tenant. */
public final class FallbackSweepLedger {
    private final String code;
    private final String label;
    private final String summary;
    private final int windowDays;
    private int version;
    private final double principal;
    private final List<String> tags;
    private final double fxRate;
    private int updatedAt;
    private FallbackSweepLedgerStatus status;

    public FallbackSweepLedger(
            String code,
            String label,
            String summary,
            int windowDays,
            int version,
            double principal,
            List<String> tags,
            double fxRate,
            int updatedAt,
            FallbackSweepLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.windowDays = windowDays;
        this.version = version;
        this.principal = principal;
        this.tags = tags;
        this.fxRate = fxRate;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public FallbackSweepLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSweepLedgerStatus status) {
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

    public boolean canMoveTo(FallbackSweepLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackSweepLedgerStatus.PENDING || next == FallbackSweepLedgerStatus.ACTIVE;
            }
            case PENDING -> {
                return next == FallbackSweepLedgerStatus.ACTIVE;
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
                return next == FallbackSweepLedgerStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackSweepLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback sweep ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback sweep ledger", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round(((double) updatedAt - fxRate) * 100.0) / 100.0;
    }

    public FallbackSweepLedger copy() {
        return new FallbackSweepLedger(
                code,
                label,
                summary,
                windowDays,
                version,
                principal,
                tags,
                fxRate,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
