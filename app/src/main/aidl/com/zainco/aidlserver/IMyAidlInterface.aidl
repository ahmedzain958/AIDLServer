// IMyAidlInterface.aidl
package com.zainco.aidlserver;

parcelable Dummy;

interface IMyAidlInterface {
    int calculate(int a, int b);
    String getMessage();
    Dummy transformation(in Dummy dummy);
}