package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.text.Text;

/** A batched contract bundle as the contract team keeps it. */
public final class BatchedContractBundle {
    private String code;
    private String name;
    private String locale;
    private final double minimum;
    private final double fxRate;
    private String phone;
    private final String reviewer;
    private final boolean pinned;
    private final int durationMinutes;
    private BatchedContractBundleStatus status;

    public BatchedContractBundle(
            String code,
            String name,
            String locale,
            double minimum,
            double fxRate,
            String phone,
            String reviewer,
            boolean pinned,
            int durationMinutes,
            BatchedContractBundleStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.minimum = minimum;
        this.fxRate = fxRate;
        this.phone = phone;
        this.reviewer = reviewer;
        this.pinned = pinned;
        this.durationMinutes = durationMinutes;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BatchedContractBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedContractBundleStatus status) {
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

    public boolean canMoveTo(BatchedContractBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedContractBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched contract bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(minimum * (double) durationMinutes * 100.0) / 100.0;
    }

    public BatchedContractBundle copy() {
        return new BatchedContractBundle(
                code,
                name,
                locale,
                minimum,
                fxRate,
                phone,
                reviewer,
                pinned,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
